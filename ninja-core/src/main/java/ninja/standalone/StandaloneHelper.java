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
package ninja.standalone;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.ServerSocket;
import java.net.URI;
import java.net.URL;
import java.security.KeyStore;
import java.util.Iterator;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import ninja.utils.ForwardingServiceLoader;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Helper utilities for working with standalone applications.
 */
public class StandaloneHelper {

    static private final Logger log = LoggerFactory.getLogger(StandaloneHelper.class);

    static private final String URI_SCHEME_CLASSPATH = "classpath";

    static public int findAvailablePort(int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public Class<? extends Standalone> resolveStandaloneClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // used for testing (so we can inject mocks of system static methods)
    static Class<? extends Standalone> resolveStandaloneClass(String standaloneClassNameSystemProperty, ForwardingServiceLoader<Standalone> standaloneServiceLoader, String standaloneClassNameDefaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public Standalone create(Class<? extends Standalone> standaloneClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void checkContextPath(String contextPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public InputStream openKeyStoreInput(URI uri) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public KeyStore loadKeyStore(URI uri, char[] password) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public SSLContext createSSLContext(URI keystoreUri, char[] keystorePassword, URI truststoreUri, char[] truststorePassword) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
