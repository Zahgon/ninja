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

import com.google.inject.Injector;
import ninja.Bootstrap;
import ninja.utils.NinjaPropertiesImpl;

public class NinjaConsole extends AbstractConsole<NinjaConsole> {

    private ConsoleBootstrap bootstrap;

    public NinjaConsole() {
        super("NinjaConsole");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doConfigure() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doStart() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public class ConsoleBootstrap extends Bootstrap {

        public ConsoleBootstrap(NinjaPropertiesImpl ninjaProperties) {
            super(ninjaProperties);
        }

        @Override
        public void initRoutes() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
