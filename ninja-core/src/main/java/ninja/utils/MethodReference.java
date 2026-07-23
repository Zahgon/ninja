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
package ninja.utils;

import java.lang.reflect.Method;
import java.util.Objects;

/**
 * Compound key of a Class and the name of a method in it. Primarily used for
 * reverse route lookups.
 */
public class MethodReference {

    private final Class declaringClass;

    private final String methodName;

    public MethodReference(Class declaringClass, String methodName) {
        this.declaringClass = declaringClass;
        this.methodName = methodName;
    }

    public MethodReference(Method method) {
        this(method.getDeclaringClass(), method.getName());
    }

    public Class getDeclaringClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
