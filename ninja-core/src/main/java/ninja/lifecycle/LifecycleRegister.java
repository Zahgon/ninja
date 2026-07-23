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

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.common.collect.Lists;
import com.google.inject.Singleton;

/**
 * Register of lifecycle classes
 *
 * @author James Roper
 */
@Singleton
class LifecycleRegister {

    private static final Logger log = LoggerFactory.getLogger(LifecycleRegister.class);

    private final List<Target> startables = Collections.synchronizedList(new ArrayList<Target>());

    private final List<Target> disposables = Collections.synchronizedList(new ArrayList<Target>());

    private final AtomicBoolean started = new AtomicBoolean(false);

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerStartable(Target target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerDisposable(Target target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokeTarget(Target target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
