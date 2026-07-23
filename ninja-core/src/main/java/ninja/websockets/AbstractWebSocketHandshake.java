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

import java.util.Set;

abstract public class AbstractWebSocketHandshake implements WebSocketHandshake {

    private Set<String> requestedProtocols;

    private String selectedProtocol;

    @Override
    public Set<String> getRequestedProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestedProtocols(Set<String> requestedProtocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSelectedProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean selectProtocol(String subprotocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
