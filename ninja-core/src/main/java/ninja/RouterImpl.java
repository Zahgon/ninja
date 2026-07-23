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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import ninja.utils.MethodReference;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Provider;
import java.lang.reflect.Method;
import ninja.websockets.WebSockets;

public class RouterImpl implements Router {

    static private final Logger logger = LoggerFactory.getLogger(RouterImpl.class);

    private final NinjaProperties ninjaProperties;

    private final List<RouteBuilderImpl> allRouteBuilders = new ArrayList<>();

    private final Injector injector;

    private final WebSockets webSockets;

    private List<Route> routes;

    // for fast reverse route lookups
    private Map<MethodReference, Route> reverseRoutes;

    private final Provider<RouteBuilderImpl> routeBuilderImplProvider;

    @Inject
    public RouterImpl(Injector injector, NinjaProperties ninjaProperties, WebSockets webSockets, Provider<RouteBuilderImpl> routeBuilderImplProvider) {
        this.injector = injector;
        this.ninjaProperties = ninjaProperties;
        this.webSockets = webSockets;
        this.routeBuilderImplProvider = routeBuilderImplProvider;
    }

    @Override
    public Route getRouteFor(String httpMethod, String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(Class<?> controllerClass, String controllerMethodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(Class<?> controllerClass, String controllerMethodName, Object... parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(Class<?> controllerClass, String controllerMethodName, Map<String, Object> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(Class<?> controllerClass, String controllerMethodName, Optional<Map<String, Object>> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(MethodReference controllerMethodRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(MethodReference controllerMethodRef, Map<String, Object> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(MethodReference controllerMethodRef, Object... parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReverseRoute(MethodReference controllerMethodRef, Optional<Map<String, Object>> parameterMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void compileRoutes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Route> getRoutes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder GET() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder POST() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder PUT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder DELETE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder OPTIONS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder HEAD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder WS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RouteBuilder METHOD(String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void verifyRoutesCompiled() {
        if (routes == null) {
            throw new IllegalStateException("Routes not compiled!");
        }
    }

    @Override
    public Optional<Route> getRouteForControllerClassAndMethod(Class<?> controllerClass, String controllerMethodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void logRoutes() {
        // determine the width of the columns
        int maxMethodLen = 0;
        int maxPathLen = 0;
        int maxControllerLen = 0;
        for (Route route : getRoutes()) {
            maxMethodLen = Math.max(maxMethodLen, route.getHttpMethod().length());
            maxPathLen = Math.max(maxPathLen, route.getUri().length());
            if (route.getControllerClass() != null) {
                int controllerLen = route.getControllerClass().getName().length() - +route.getControllerMethod().getName().length();
                maxControllerLen = Math.max(maxControllerLen, controllerLen);
            }
        }
        // log the routing table
        int borderLen = 10 + maxMethodLen + maxPathLen + maxControllerLen;
        String border = Strings.padEnd("", borderLen, '-');
        logger.info(border);
        logger.info("Registered routes");
        logger.info(border);
        for (Route route : getRoutes()) {
            if (route.getControllerClass() != null) {
                logger.info("{} {}  =>  {}::{}", Strings.padEnd(route.getHttpMethod(), maxMethodLen, ' '), Strings.padEnd(route.getUri(), maxPathLen, ' '), route.getControllerClass().getName(), route.getControllerMethod().getName());
            } else {
                logger.info("{} {}", route.getHttpMethod(), route.getUri());
            }
        }
    }
}
