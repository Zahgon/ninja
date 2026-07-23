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
package ninja.validation;

import java.util.List;
import java.util.Map;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

/**
 * Validation object
 *
 * @author James Roper
 * @author Philip Sommer
 * @author Jonathan Lannoy
 */
public class ValidationImpl implements Validation {

    private final static String HIBERNATE_VALIDATION_PREFIX = "org.hibernate.";

    private final static String JAVAX_VALIDATION_PREFIX = "javax.validation.";

    private final Map<String, List<ConstraintViolation>> violations = Maps.newHashMap();

    @Override
    public boolean hasViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasViolation(String paramName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ConstraintViolation> getViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ConstraintViolation> getViolations(String paramName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addViolation(ConstraintViolation violation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFieldViolation(FieldViolation fieldViolation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFieldViolation(String field, ConstraintViolation constraintViolation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasFieldViolation(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldViolation> getFieldViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldViolation> getFieldViolations(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBeanViolation(FieldViolation fieldViolation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasBeanViolation(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasBeanViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldViolation> getBeanViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldViolation> getBeanViolations(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ConstraintViolation> getGeneralViolations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
