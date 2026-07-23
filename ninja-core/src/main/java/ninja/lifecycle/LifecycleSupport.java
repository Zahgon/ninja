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
package ninja.lifecycle;

import java.lang.reflect.Method;
import com.google.inject.AbstractModule;
import com.google.inject.Module;
import com.google.inject.TypeLiteral;
import com.google.inject.matcher.Matchers;
import com.google.inject.spi.InjectionListener;
import com.google.inject.spi.TypeEncounter;
import com.google.inject.spi.TypeListener;

/**
 * Guice support for lifecycle
 *
 * @author James Roper
 */
public class LifecycleSupport {

    private final LifecycleRegister lifecycleRegister = new LifecycleRegister();

    public static Module getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LifecycleSupport() {
    }

    private class LifecycleAnnotatedListener implements TypeListener {

        @Override
        public <I> void hear(TypeLiteral<I> type, TypeEncounter<I> encounter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class LifecycleListener<I> implements InjectionListener<I> {

        @Override
        public void afterInjection(final I injectee) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean hasLifecycleMethod(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerLifecycle(Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Module constructModule() {
        return new AbstractModule() {

            @Override
            protected void configure() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }
}
