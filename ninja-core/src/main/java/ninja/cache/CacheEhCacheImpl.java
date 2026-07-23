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
package ninja.cache;

import java.util.HashMap;
import java.util.Map;
import net.sf.ehcache.CacheManager;
import net.sf.ehcache.Element;
import ninja.lifecycle.Dispose;
import org.slf4j.Logger;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * EhCache implementation.
 *
 * <p>Ehcache is an open source, standards-based cache used to boost performance,
 * offload the database and simplify scalability. Ehcache is robust, proven and
 * full-featured and this has made it the most widely-used Java-based cache.</p>
 *
 * See https://www.ehcache.org/
 *
 * expiration is specified in seconds
 *
 * Heavily inspired by excellent Play! 1.2.5 implementation.
 */
@Singleton
public class CacheEhCacheImpl implements Cache {

    private final CacheManager ehCacheManager;

    private final net.sf.ehcache.Cache ehCache;

    private final String cacheName = "ninja";

    private final Logger logger;

    @Inject
    public CacheEhCacheImpl(Logger logger) {
        this.logger = logger;
        this.ehCacheManager = CacheManager.create();
        this.ehCacheManager.addCacheIfAbsent(cacheName);
        this.ehCache = ehCacheManager.getCache(cacheName);
    }

    public void add(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized long decr(String key, int by) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> get(String[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized long incr(String key, int by) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replace(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean safeAdd(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean safeDelete(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean safeReplace(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean safeSet(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dispose
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
