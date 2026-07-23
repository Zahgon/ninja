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
package ninja.websockets;

import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.commons.lang.StringUtils;

/**
 * Utilities for implementing WebSockets.
 *
 * @author jjlauer
 */
public class WebSocketUtils {

    // Attribute key for context storage of the endpoint instance to use
    // for continuation of a websocket handshake
    static public final String ATTRIBUTE_ENDPOINT = "ninja.websocket.endpoint";

    static public final String ATTRIBUTE_HANDSHAKE = "ninja.websocket.handshake";

    static public Set<String> parseProtocolRequestHeader(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
