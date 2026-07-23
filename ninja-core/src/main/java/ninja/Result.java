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

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import ninja.exceptions.InternalServerErrorException;
import ninja.utils.DateUtil;
import ninja.utils.NoHttpBody;
import ninja.utils.ResponseStreams;
import ninja.utils.SwissKnife;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.ByteStreams;
import java.io.InputStream;

public class Result {

    private final Logger logger = LoggerFactory.getLogger(Result.class);

    // /////////////////////////////////////////////////////////////////////////
    // HTTP Status codes (for convenience)
    // /////////////////////////////////////////////////////////////////////////
    public static final int SC_101_SWITCHING_PROTOCOLS = 101;

    public static final int SC_200_OK = 200;

    public static final int SC_201_CREATED = 201;

    public static final int SC_204_NO_CONTENT = 204;

    // for redirects:
    public static final int SC_300_MULTIPLE_CHOICES = 300;

    public static final int SC_301_MOVED_PERMANENTLY = 301;

    public static final int SC_302_FOUND = 302;

    public static final int SC_303_SEE_OTHER = 303;

    public static final int SC_304_NOT_MODIFIED = 304;

    public static final int SC_307_TEMPORARY_REDIRECT = 307;

    public static final int SC_400_BAD_REQUEST = 400;

    public static final int SC_401_UNAUTHORIZED = 401;

    public static final int SC_403_FORBIDDEN = 403;

    public static final int SC_404_NOT_FOUND = 404;

    public static final int SC_500_INTERNAL_SERVER_ERROR = 500;

    public static final int SC_501_NOT_IMPLEMENTED = 501;

    // /////////////////////////////////////////////////////////////////////////
    // Some MIME types (for convenience)
    // /////////////////////////////////////////////////////////////////////////
    public static final String TEXT_HTML = "text/html";

    public static final String TEXT_PLAIN = "text/plain";

    public static final String APPLICATION_JSON = "application/json";

    /* @deprecated Naming mistake - Please use APPLICATION_JSON instead! */
    @Deprecated
    public static final String APPLICATON_JSON = APPLICATION_JSON;

    public static final String APPLICATION_JSONP = "application/javascript";

    /* @deprecated Naming mistake - Please use APPLICATION_JSONP instead! */
    @Deprecated
    public static final String APPLICATON_JSONP = APPLICATION_JSONP;

    public static final String APPLICATION_XML = "application/xml";

    public static final String APPLICATION_OCTET_STREAM = "application/octet-stream";

    // This is a marker. Returning something like
    // Result.html().render(NO_HTTP_BODY) will cause all body rendering
    // to be bypassed. This effectively means you'll return only headers and no body
    // useful for "no content" style responses.
    public static final NoHttpBody NO_HTTP_BODY = new NoHttpBody();

    // /////////////////////////////////////////////////////////////////////////
    // Finally we got to the core of this class...
    // /////////////////////////////////////////////////////////////////////////
    /* Used as redirection header */
    public static final String LOCATION = "Location";

    public static final String CACHE_CONTROL = "Cache-Control";

    public static final String CACHE_CONTROL_DEFAULT_NOCACHE_VALUE = "no-cache, no-store, max-age=0, must-revalidate";

    public static final String DATE = "Date";

    public static final String EXPIRES = "Expires";

    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";

    private int statusCode;

    private Class<?> jsonView;

    /* The object that will be rendered. Could be a Java Pojo. Or a map. Or xyz. Will be
     * handled by the TemplateReneringEngine. */
    private Object renderable;

    /**
     * Something like: "text/html" or "application/json"
     */
    private String contentType;

    /**
     * If content type is not set AND supported type does not match accept
     * header of request this fallback will be used. If it is not set
     * a bad request exception will be thrown.
     */
    private Optional<String> fallbackContentType = Optional.empty();

    /**
     * A list of content types this result will handle. If you got a general
     * person object you can render it via application/json and application/xml
     * without changing anything inside your controller for instance.
     */
    private final List<String> supportedContentTypes = Lists.newArrayList();

    /**
     * A newly created Result will handle those three result types out of
     * the box.
     */
    private final static List<String> DEFAULT_SUPPORTED_CONTENT_TYPES = ImmutableList.of(TEXT_HTML, APPLICATION_JSON, APPLICATION_XML);

    /**
     * Something like: "utf-8" => will be appended to the content-type. eg
     * "text/html; charset=utf-8"
     */
    private String charset;

    private Map<String, String> headers;

    private List<Cookie> cookies;

    private String template;

    /**
     * A result. Sets utf-8 as charset and status code by default.
     * Refer to {@link Result#SC_200_OK}, {@link Result#SC_204_NO_CONTENT} and so on
     * for some short cuts to predefined results.
     *
     * @param statusCode The status code to set for the result.
     *                    Shortcuts to the code at: {@link Result#SC_200_OK}
     */
    public Result(int statusCode) {
        this.statusCode = statusCode;
        this.charset = "utf-8";
        this.headers = Maps.newHashMap();
        this.cookies = Lists.newArrayList();
    }

    public Object getRenderable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(Map<String, Object> mapToRender) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(Entry<String, Object> entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(Renderable renderable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method directly renders the String to the output. It completely
     * bypasses any rendering engine.
     *
     * Thus you can render anything you want.
     *
     * Chaining of resultRaw().resultRaw()... is NOT supported. Mixing with
     * render() is NOT supported.
     *
     * It is always recommended to implement your own RenderingEngine OR use
     * existing rendering engines.
     *
     * Example: <code>
     * public Result controllerMethod() {
     *    String customJson = "{\"user\" : \"john@woo.com\"}";
     *
     *    return Results.json().renderRaw(customJson);
     * }
     * </code>
     *
     * @param string
     *            The string to render.
     * @return A result that will render the string directly to the output
     *         stream.
     * @deprecated => use text().render(string), html().render(string),
     *             json().render(string), xml().render(string), or
     *             contentType(type).render(string).
     */
    @Deprecated
    public Result renderRaw(final String string) {
        Renderable renderable = new Renderable() {

            @Override
            public void render(Context context, Result result) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        render(renderable);
        return this;
    }

    public Result renderRaw(final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result render(final InputStream input, boolean close) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result charset(String charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the content type
     *
     * @param contentType
     * @Deprecated => please use shortcut contentType(...)
     */
    @Deprecated
    public Result setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

    public Result contentType(String contentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result supportedContentType(String contentTypeSupportedByThisResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result supportedContentTypes(String... contentTypesSupportedByThisResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> supportedContentTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> fallbackContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result fallbackContentType(String fallbackContentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result addHeader(String headerName, String headerContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Cookie getCookie(String cookieName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Cookie> getCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result addCookie(Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result unsetCookie(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStatusCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result status(int statusCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result template(String template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getJsonView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result jsonView(Class<?> jsonView) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result redirect(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result redirectTemporary(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result html() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result json() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result jsonp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result text() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result xml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Result doNotCacheContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertObjectNoRenderableOrThrowException(Object object) {
        if (object instanceof Renderable) {
            throw new IllegalArgumentException("You already want to render a Renderable class. " + "Adding more items to render is not supported.");
        }
    }
}
