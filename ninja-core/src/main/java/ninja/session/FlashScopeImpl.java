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
package ninja.session;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import ninja.Context;
import ninja.Cookie;
import ninja.utils.CookieDataCodec;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;

/**
 * Default FlashScope implementation.
 */
public class FlashScopeImpl implements FlashScope {

    static private Logger log = LoggerFactory.getLogger(FlashScopeImpl.class);

    private final Map<String, String> currentFlashCookieData = new HashMap<>();

    private final Map<String, String> outgoingFlashCookieData = new HashMap<>();

    private final String applicationCookiePrefix;

    @Inject
    public FlashScopeImpl(NinjaProperties ninjaProperties) {
        this.applicationCookiePrefix = ninjaProperties.getOrDie(NinjaConstant.applicationCookiePrefix);
    }

    @Override
    public void init(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("UseSpecificCatch")
    public void save(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Flash key may not be null");
        }
        if (key.contains(":")) {
            throw new IllegalArgumentException("Flash key may not contain character ':'");
        }
    }

    @Override
    public void now(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void error(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void success(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void discard(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void discard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void keep(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void keep() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearCurrentFlashCookieData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getCurrentFlashCookieData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getOutgoingFlashCookieData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
