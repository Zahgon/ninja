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

/**
 * Thread local storage of a WebSocket handshake.
 *
 * @author jjlauer
 */
public class Jsr356HandshakeThreadLocal {

    static private final ThreadLocal<Jsr356Handshake> INSTANCE = new ThreadLocal<Jsr356Handshake>() {

        @Override
        protected Jsr356Handshake initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    static public Jsr356Handshake get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public void set(Jsr356Handshake handshake) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
