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

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import ninja.ControllerMethods.ControllerMethod;
import ninja.ReverseRouter.Builder;
import ninja.utils.LambdaRoute;
import ninja.utils.MethodReference;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.inject.Inject;

/**
 * Reverse routing. Lookup the uri associated with a controller method.
 *
 * @author Joe Lauer (jjlauer)
 */
public class ReverseRouter implements WithControllerMethod<Builder> {

    static private final Logger log = LoggerFactory.getLogger(ReverseRouter.class);

    static public class Builder {

        private final String contextPath;

        private final Route route;

        private String scheme;

        private String hostname;

        private Map<String, String> pathParams;

        private Map<String, String> queryParams;

        public Builder(String contextPath, Route route) {
            this.contextPath = contextPath;
            this.route = route;
        }

        public Builder scheme(String scheme) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder absolute(String scheme, String hostname) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder absolute(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Route getRoute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<String, String> getPathParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<String, String> getQueryParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder pathParam(String name, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder rawPathParam(String name, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Builder setPathParam(String name, Object value, boolean raw) {
            Objects.requireNonNull(name, "name required");
            Objects.requireNonNull(value, "value required");
            if (route.getParameters() == null || !route.getParameters().containsKey(name)) {
                throw new IllegalArgumentException("Reverse route " + route.getUri() + " does not have a path parameter '" + name + "'");
            }
            if (this.pathParams == null) {
                this.pathParams = new LinkedHashMap<>();
            }
            this.pathParams.put(name, safeValue(value, raw));
            return this;
        }

        public Builder queryParam(String name, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder rawQueryParam(String name, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Builder setQueryParam(String name, Object value, boolean raw) {
            Objects.requireNonNull(name, "name required");
            if (this.queryParams == null) {
                // retain ordering
                this.queryParams = new LinkedHashMap<>();
            }
            this.queryParams.put(name, safeValue(value, raw));
            return this;
        }

        private String safeValue(Object value, boolean raw) {
            String s = (value == null ? null : value.toString());
            if (!raw && s != null) {
                try {
                    s = URLEncoder.encode(s, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    throw new IllegalArgumentException(e);
                }
            }
            return s;
        }

        private int safeMapSize(Map map) {
            return (map != null ? map.size() : 0);
        }

        public String build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Result redirect() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final NinjaProperties ninjaProperties;

    private final Router router;

    @Inject
    public ReverseRouter(NinjaProperties ninjaProperties, Router router) {
        this.ninjaProperties = ninjaProperties;
        this.router = router;
    }

    public Builder with(Class<?> controllerClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Builder with(MethodReference methodRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Builder with(ControllerMethod controllerMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Builder builder(Class<?> controllerClass, String methodName) {
        Optional<Route> route = this.router.getRouteForControllerClassAndMethod(controllerClass, methodName);
        if (route.isPresent()) {
            return new Builder(this.ninjaProperties.getContextPath(), route.get());
        }
        throw new IllegalArgumentException("Reverse route not found for " + controllerClass.getCanonicalName() + "." + methodName);
    }
}
