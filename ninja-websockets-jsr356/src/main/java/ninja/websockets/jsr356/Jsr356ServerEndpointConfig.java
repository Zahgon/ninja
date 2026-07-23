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
package ninja.websockets.jsr356;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.websocket.Decoder;
import javax.websocket.Encoder;
import javax.websocket.Extension;
import javax.websocket.server.ServerEndpointConfig;
import ninja.Route;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Jsr356ServerEndpointConfig implements ServerEndpointConfig {

    static private final Logger log = LoggerFactory.getLogger(Jsr356ServerEndpointConfig.class);

    private final Jsr356ServerEndpointConfigurator configurator;

    private final Route route;

    public Jsr356ServerEndpointConfig(Route route) {
        this.configurator = new Jsr356ServerEndpointConfigurator();
        this.route = route;
    }

    @Override
    public Class<?> getEndpointClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getSubprotocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Extension> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Configurator getConfigurator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Class<? extends Encoder>> getEncoders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Class<? extends Decoder>> getDecoders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getUserProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
