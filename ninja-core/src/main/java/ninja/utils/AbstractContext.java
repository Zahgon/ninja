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
package ninja.utils;

import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import ninja.bodyparser.BodyParserEngine;
import ninja.bodyparser.BodyParserEngineManager;
import ninja.params.ParamParsers;
import ninja.session.FlashScope;
import ninja.session.Session;
import ninja.validation.Validation;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;
import com.google.inject.Injector;
import ninja.ContentTypes;
import ninja.Context;
import ninja.Cookie;
import ninja.Result;
import ninja.Route;

/**
 * Abstract Context.Impl that implements features that are not reliant
 * on the concrete Context implementation.  For example, a concrete implementation
 * may have to provide a <code>getHeader()</code> method, but this class could
 * supply a default implementation of <code>getAcceptContentType()</code> since
 * it only needs to fetch a value from <code>getHeader()</code>.
 *
 * When adding features to a <code>Context</code> please think about whether
 * it should be fully or partially implemented here or in the concrete implementation.
 */
abstract public class AbstractContext implements Context.Impl {

    private static final Splitter splitter = Splitter.on(',').trimResults().omitEmptyStrings();

    static final private Logger logger = LoggerFactory.getLogger(AbstractContext.class);

    // subclasses need to access these
    final protected BodyParserEngineManager bodyParserEngineManager;

    final protected FlashScope flashScope;

    final protected NinjaProperties ninjaProperties;

    final protected Session session;

    final protected Validation validation;

    final protected Injector injector;

    final protected ParamParsers paramParsers;

    protected Route route;

    // in async mode these values will be set to null so its critical they
    // are saved when a context is initialized
    private String requestPath;

    private String contextPath;

    @Inject
    public AbstractContext(BodyParserEngineManager bodyParserEngineManager, FlashScope flashScope, NinjaProperties ninjaProperties, Session session, Validation validation, Injector injector, ParamParsers paramParsers) {
        this.bodyParserEngineManager = bodyParserEngineManager;
        this.flashScope = flashScope;
        this.ninjaProperties = ninjaProperties;
        this.session = session;
        this.validation = validation;
        this.injector = injector;
        this.paramParsers = paramParsers;
    }

    protected void init(String contextPath, String requestPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRoute(Route route) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Route getRoute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Validation getValidation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    @Override
    public FlashScope getFlashCookie() {
        return flashScope;
    }

    @Override
    public FlashScope getFlashScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    @Override
    public Session getSessionCookie() {
        return session;
    }

    @Override
    public Session getSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContextPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the "real" address of the client connection.  Does not take any
     * header (e.g. X-Forwarded-For) into account.
     * @return The real address of the client connection
     */
    abstract protected String getRealRemoteAddr();

    @Override
    public String getRemoteAddr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getAttribute(String name, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPathParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPathParameterEncoded(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getPathParameterAsInteger(String key) {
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
    public <T> T getParameterAs(String key, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getParameterAs(String key, Class<T> clazz, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T parseBody(Class<T> classOfT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCookieValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unsetCookie(Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void asyncRequestComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResponseStreams finalizeHeaders(Result result, Boolean handleFlashAndSessionCookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseStreams finalizeHeadersWithoutFlashAndSessionCookie(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseStreams finalizeHeaders(Result result) {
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
    public boolean isRequestJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRequestXml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class MediaRange implements Comparable {

        @Override
        public int compareTo(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final Splitter splitter = Splitter.on(';').trimResults();

        private String mediaRange;

        private double weight;

        private List<String> extensions;

        public MediaRange(String value) {
            List<String> parts = splitter.splitToList(value);
            this.mediaRange = parts.get(0);
            Optional<String> weight = parts.stream().filter(part -> part.startsWith("q=")).findFirst();
            this.weight = Double.parseDouble(weight.orElse("q=1").replace("q=", ""));
            this.extensions = parts.stream().filter(part -> !part.startsWith("q=")).filter(part -> part.contains("=")).collect(Collectors.toList());
        }
    }
}
