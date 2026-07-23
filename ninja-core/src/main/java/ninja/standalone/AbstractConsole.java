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

import com.google.common.base.Preconditions;
import com.google.inject.CreationException;
import java.util.Map;
import java.util.Optional;
import ninja.utils.NinjaMode;
import ninja.utils.NinjaModeHelper;
import ninja.utils.NinjaPropertiesImpl;
import ninja.utils.OverlayedNinjaProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract Console that implements most functionality required to write
 * a concrete Console.  See NinjaConsole for example concrete implementation.
 * @param <T> The concrete console implementation
 */
public abstract class AbstractConsole<T extends AbstractConsole> implements Console<T> {

    // allow logger to take on persona of concrete class
    final protected Logger logger = LoggerFactory.getLogger(this.getClass());

    // can all be changed prior to configure()
    protected NinjaMode ninjaMode;

    protected Optional<String> externalConfigurationPath = Optional.empty();

    protected String name;

    // internal state
    protected boolean configured;

    protected boolean started;

    // after configure()
    protected NinjaPropertiesImpl ninjaProperties;

    // after configure()
    protected OverlayedNinjaProperties overlayedNinjaProperties;

    protected Optional<Map<String, String>> overridePropertiesOpt = Optional.empty();

    protected Optional<com.google.inject.Module> overrideModuleOpt = Optional.empty();

    public AbstractConsole(String name) {
        // set mode as quickly as possible (can still be changed before configure())
        this.ninjaMode = NinjaModeHelper.determineModeFromSystemPropertiesOrProdIfNotSet();
        this.name = name;
        this.configured = false;
        this.started = false;
    }

    @Override
    public final T configure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final T start() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final T shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void doPreConfigure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void doPostConfigure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void doConfigure() throws Exception;

    protected abstract void doStart() throws Exception;

    protected abstract void doShutdown();

    protected void logStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkNotConfigured() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkConfigured() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // semi-builder pattern
    @Override
    public NinjaMode getNinjaMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T ninjaMode(NinjaMode ninjaMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getExternalConfigurationPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T externalConfigurationPath(String externalConfigurationPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T name(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NinjaPropertiesImpl getNinjaProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T overrideModule(com.google.inject.Module overrideModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T overrideProperties(Map<String, String> overrideProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Exception tryToUnwrapInjectorException(Exception exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
