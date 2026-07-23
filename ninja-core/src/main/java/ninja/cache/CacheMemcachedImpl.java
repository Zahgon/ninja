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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.spy.memcached.AddrUtil;
import net.spy.memcached.ConnectionFactory;
import net.spy.memcached.ConnectionFactoryBuilder;
import net.spy.memcached.MemcachedClient;
import net.spy.memcached.auth.AuthDescriptor;
import net.spy.memcached.auth.PlainCallbackHandler;
import net.spy.memcached.transcoders.SerializingTranscoder;
import ninja.lifecycle.Dispose;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import org.slf4j.Logger;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Memcached implementation (using http://code.google.com/p/spymemcached/)
 * expiration is specified in seconds.
 *
 * Heavily inspired by excellent Play! 1.2.5 implementation.
 */
@Singleton
public class CacheMemcachedImpl implements Cache {

    private final Logger logger;

    private final MemcachedClient client;

    private final SerializingTranscoder tc;

    private final NinjaProperties ninjaProperties;

    @Inject
    public CacheMemcachedImpl(final Logger logger, final NinjaProperties ninjaProperties) throws Exception {
        this.logger = logger;
        this.ninjaProperties = ninjaProperties;
        this.tc = new SerializingTranscoder() {

            @Override
            protected Object deserialize(byte[] data) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            protected byte[] serialize(Object object) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        System.setProperty("net.spy.log.LoggerImpl", "net.spy.memcached.compat.log.Log4JLogger");
        List<InetSocketAddress> addrs;
        String allMemcachedHosts = ninjaProperties.getOrDie(NinjaConstant.MEMCACHED_HOST);
        addrs = AddrUtil.getAddresses(allMemcachedHosts);
        String memcachedUser = ninjaProperties.get(NinjaConstant.MEMCACHED_USER);
        if (memcachedUser != null) {
            String memcachePassword = ninjaProperties.getOrDie(NinjaConstant.MEMCACHED_PASSWORD);
            // Use plain SASL to connect to memcached
            AuthDescriptor ad = new AuthDescriptor(new String[] { "PLAIN" }, new PlainCallbackHandler(memcachedUser, memcachePassword));
            ConnectionFactory cf = new ConnectionFactoryBuilder().setProtocol(ConnectionFactoryBuilder.Protocol.BINARY).setAuthDescriptor(ad).build();
            client = new MemcachedClient(cf, addrs);
        } else {
            client = new MemcachedClient(addrs);
        }
    }

    public void add(String key, Object value, int expiration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> get(String[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long incr(String key, int by) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long decr(String key, int by) {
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
