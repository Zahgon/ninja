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
package ninja.servlet;

import ninja.Bootstrap;
import ninja.Context;
import ninja.utils.NinjaPropertiesImpl;
import com.google.inject.AbstractModule;
import com.google.inject.servlet.ServletModule;
import java.util.Optional;
import ninja.utils.SwissKnife;

/**
 * Ninja bootstrap for servlet environments.  Binds the context implementation
 * as well as attempting to load conf.ServletModule.
 */
public class NinjaServletBootstrap extends Bootstrap {

    public NinjaServletBootstrap(NinjaPropertiesImpl ninjaProperties, Optional<com.google.inject.Module> overrideModule) {
        super(ninjaProperties, overrideModule);
    }

    @Override
    protected void configure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
