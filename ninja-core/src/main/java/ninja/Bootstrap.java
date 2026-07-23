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
package ninja;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ninja.application.ApplicationRoutes;
import ninja.logging.LogbackConfigurator;
import ninja.utils.NinjaConstant;
import ninja.utils.NinjaProperties;
import ninja.utils.NinjaPropertiesImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.base.Preconditions;
import com.google.inject.AbstractModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.Stage;
import com.google.inject.util.Modules;
import ninja.conf.FrameworkModule;
import ninja.conf.NinjaBaseModule;
import ninja.conf.NinjaClassicModule;
import ninja.utils.NinjaBaseDirectoryResolver;
import ninja.utils.SwissKnife;

/**
 * Bootstrap for a Ninja application.  Assists with initializing logging,
 * configuring Guice injector, applying user-defined Guice modules/bindings,
 * creates the injector, and compiles the routes.
 *
 * Subclasses will likely want to provide an inherited configure() method that
 * adds modules specific to the subclassed Bootstrap.  See ninja-servlet
 * and NinjaServletContext for an example of a subclass.
 */
public class Bootstrap {

    static private final Logger logger = LoggerFactory.getLogger(Bootstrap.class);

    static public final String APPLICATION_GUICE_MODULE_CONVENTION_LOCATION = "conf.Module";

    static public final String APPLICATION_GUICE_SERVLET_MODULE_CONVENTION_LOCATION = "conf.ServletModule";

    static public final String ROUTES_CONVENTION_LOCATION = "conf.Routes";

    static public final String NINJA_CONVENTION_LOCATION = "conf.Ninja";

    private final NinjaPropertiesImpl ninjaProperties;

    private final Optional<com.google.inject.Module> overrideModuleOpt;

    protected final NinjaBaseDirectoryResolver ninjaBaseDirectoryResolver;

    private final List<Module> modulesToLoad;

    private final Optional<String> applicationModulesBasePackage;

    private Injector injector = null;

    public Bootstrap(NinjaPropertiesImpl ninjaProperties) {
        this(ninjaProperties, Optional.empty());
    }

    public Bootstrap(NinjaPropertiesImpl ninjaProperties, Optional<com.google.inject.Module> overrideModuleOpt) {
        Preconditions.checkNotNull(ninjaProperties);
        Preconditions.checkNotNull(overrideModuleOpt);
        this.ninjaProperties = ninjaProperties;
        this.overrideModuleOpt = overrideModuleOpt;
        this.modulesToLoad = new ArrayList<>();
        // custom base package for application modules (e.g. com.example.conf.Routes)
        this.applicationModulesBasePackage = Optional.ofNullable(ninjaProperties.get(NinjaConstant.APPLICATION_MODULES_BASE_PACKAGE));
        this.ninjaBaseDirectoryResolver = new NinjaBaseDirectoryResolver(ninjaProperties);
    }

    public synchronized void boot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addModule(Module module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void configure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initInjector() throws Exception {
        Module combinedModules;
        if (overrideModuleOpt.isPresent()) {
            // This is for instance useful in tests.
            // You can override bindings using mocks.
            // These mocks are then being injected across
            // your Ninja app and can be used to verify behavior.
            //
            // In production applications you likely do not want to use this functionality.
            combinedModules = Modules.override(modulesToLoad).with(overrideModuleOpt.get());
        } else {
            combinedModules = Modules.combine(modulesToLoad);
        }
        this.injector = Guice.createInjector(Stage.PRODUCTION, combinedModules);
    }

    public void initRoutes() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initLogback() {
        // init logging at the very very top
        try {
            Class.forName("ch.qos.logback.classic.joran.JoranConfigurator");
            LogbackConfigurator.initConfiguration(ninjaProperties);
            logger.info("Successfully configured Logback.");
            // It is available
        } catch (ClassNotFoundException exception) {
            logger.info("Ninja did not configure any logging because Logback is not on the classpath (you are probably using slf4j-jdk14).");
        }
    }
}
