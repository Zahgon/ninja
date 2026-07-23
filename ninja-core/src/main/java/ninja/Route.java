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

import java.lang.reflect.Method;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.google.common.collect.Maps;
import java.util.Iterator;
import org.apache.commons.lang.StringUtils;

/**
 * A route
 */
public class Route {

    static public final String HTTP_METHOD_GET = "GET";

    static public final String HTTP_METHOD_POST = "POST";

    static public final String HTTP_METHOD_PUT = "PUT";

    static public final String HTTP_METHOD_HEAD = "HEAD";

    static public final String HTTP_METHOD_DELETE = "DELETE";

    static public final String HTTP_METHOD_OPTIONS = "OPTIONS";

    static public final String HTTP_METHOD_WEBSOCKET = "WS";

    //Matches: {id} AND {id: .*?}
    // group(1) extracts the name of the group (in that case "id").
    // group(3) extracts the regex if defined
    final static Pattern PATTERN_FOR_VARIABLE_PARTS_OF_ROUTE = Pattern.compile("\\{(.*?)(:\\s(.*?))?\\}");

    /**
     * This regex matches everything in between path slashes.
     */
    final static String VARIABLE_ROUTES_DEFAULT_REGEX = "([^/]*)";

    private final String httpMethod;

    private final String uri;

    private final Method controllerMethod;

    private final FilterChain filterChain;

    private final Map<String, RouteParameter> parameters;

    private final Pattern regex;

    public Route(String httpMethod, String uri, Method controllerMethod, FilterChain filterChain) {
        this.httpMethod = httpMethod;
        this.uri = uri;
        this.controllerMethod = controllerMethod;
        this.filterChain = filterChain;
        this.parameters = RouteParameter.parse(uri);
        this.regex = Pattern.compile(convertRawUriToRegex(uri));
    }

    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHttpMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethod(String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodPost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodPut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodDelete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodHead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpMethodWebSocket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getControllerClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Method getControllerMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FilterChain getFilterChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, RouteParameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matches(String httpMethod, String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getPathParametersEncoded(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String convertRawUriToRegex(String rawUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
