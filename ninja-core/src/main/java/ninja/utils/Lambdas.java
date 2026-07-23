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

import java.lang.invoke.SerializedLambda;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lambdas {

    private static final Logger log = LoggerFactory.getLogger(Lambdas.class);

    /**
     * The kind of lambda.  Lambdas in Java can either be references to methods
     * or anonymously defined.
     * https://docs.oracle.com/javase/tutorial/java/javaOO/methodreferences.html
     */
    public static enum Kind {

        // Reference to a static method (e.g. ContainingClass::staticMethodName)
        STATIC_METHOD_REFERENCE,
        // Reference to an instance method of a specific object (e.g. specificObject::instanceMethodName)
        SPECIFIC_INSTANCE_METHOD_REFERENCE,
        // Reference to an instance method of an arbitrary object of a particular type (e.g. ContainingClass::instanceMethodName)
        ANY_INSTANCE_METHOD_REFERENCE,
        // Anonymously defined (e.g. () -> return "a"; )
        ANONYMOUS_METHOD_REFERENCE
    }

    public static class LambdaInfo {

        private final Object lambda;

        private final Kind kind;

        private final SerializedLambda serializedLambda;

        private final Method functionalMethod;

        private final Method implementationMethod;

        public LambdaInfo(Object lambda, Kind kind, SerializedLambda serializedLambda, Method functionalMethod, Method implementationMethod) {
            this.lambda = lambda;
            this.kind = kind;
            this.serializedLambda = serializedLambda;
            this.functionalMethod = functionalMethod;
            this.implementationMethod = implementationMethod;
        }

        public Object getLambda() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Kind getKind() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SerializedLambda getSerializedLambda() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Method getFunctionalMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Method getImplementationMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean areMethodParameterCountsEqual() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static LambdaInfo reflect(Object lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SerializedLambda getSerializedLambda(Object lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getFunctionalMethod(SerializedLambda serializedLambda) throws NoSuchMethodException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getImplementationMethod(SerializedLambda serializedLambda) throws NoSuchMethodException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getMethod(String className, String methodName) throws NoSuchMethodException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getMethod(Class<?> clazz, String methodName) throws NoSuchMethodException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
