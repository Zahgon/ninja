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

import static ninja.standalone.StandaloneHelper.checkContextPath;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaMode;
import org.apache.commons.lang3.StringUtils;
import javax.net.ssl.SSLContext;

/**
 * Abstract Standalone that implements most functionality required to write
 * a concrete Standalone.  Introduces new doStart(), doStop(), and doJoin()
 * methods which are actually where you'll place most of your logic.  You'll
 * also want to subclass the configure() method to add any configuration
 * specific to your Standalone.  See NinjaJetty for example concrete implementation.
 * @param <T> The concrete standalone implementation
 */
abstract public class AbstractStandalone<T extends AbstractStandalone> extends AbstractConsole<T> implements Standalone<T>, Runnable {

    // can all be changed prior to configure()
    protected String host;

    protected Integer port;

    protected String contextPath;

    protected Long idleTimeout;

    protected Integer sslPort;

    protected URI sslKeystoreUri;

    protected String sslKeystorePassword;

    protected URI sslTruststoreUri;

    protected String sslTruststorePassword;

    // internal state
    protected List<String> serverUrls;

    protected List<String> baseUrls;

    public AbstractStandalone(String name) {
        super(name);
    }

    @Override
    protected void doPreConfigure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doPostConfigure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    final public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    final public T join() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract protected void doJoin() throws Exception;

    @Override
    public Integer getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T port(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T host(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getIdleTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T idleTimeout(long idleTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContextPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T contextPath(String contextPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getSslPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T sslPort(int sslPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI getSslKeystoreUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T sslKeystoreUri(URI keystoreUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSslKeystorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T sslKeystorePassword(String keystorePassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI getSslTruststoreUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T sslTruststoreUri(URI truststoreUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSslTruststorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T sslTruststorePassword(String truststorePassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getServerUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getBaseUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPortEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSslPortEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> createServerUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<String> createBaseUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // helpful utilities for subclasses
    protected String createServerUrl(String scheme, String host, Integer port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String createBaseUrl(String scheme, String host, Integer port, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getLoggableIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void logStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SSLContext createSSLContext() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
