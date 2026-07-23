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

import java.io.Serializable;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import javax.validation.MessageInterpolator;
import javax.validation.ValidatorFactory;
import javax.validation.metadata.ConstraintDescriptor;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.slf4j.LoggerFactory;
import com.google.inject.Inject;
import java.util.UUID;
import ninja.Context;
import ninja.Result;
import ninja.i18n.Lang;

/**
 * Built in validators.
 *
 * @author James Roper
 * @author Thibault Meyer
 */
public class Validators {

    private static String fieldKey(String fieldName, String configuredFieldKey) {
        if (configuredFieldKey.length() > 0) {
            return configuredFieldKey;
        } else {
            return fieldName;
        }
    }

    /**
     * A basic Message interpolator.
     *
     * @author Thibault Meyer
     */
    private static class NinjaContextMsgInterpolator implements MessageInterpolator.Context, Serializable {

        private final Object value;

        private final ConstraintDescriptor<?> descriptor;

        /**
         * Create message interpolator context.
         *
         * @param value      value being validated
         * @param descriptor Constraint being validated
         */
        public NinjaContextMsgInterpolator(Object value, ConstraintDescriptor<?> descriptor) {
            this.value = value;
            this.descriptor = descriptor;
        }

        @Override
        public ConstraintDescriptor<?> getConstraintDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getValidatedValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class JSRValidator implements Validator<Object> {

        private final Lang requestLanguage;

        @Inject
        public JSRValidator(Lang requestLanguage) {
            this.requestLanguage = requestLanguage;
        }

        @Override
        public void validate(Object value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Object> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class RequiredValidator implements Validator<Object> {

        private final Required required;

        public RequiredValidator(Required required) {
            this.required = required;
        }

        @Override
        public void validate(Object value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Object> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class LengthValidator implements Validator<String> {

        private final Length length;

        public LengthValidator(Length length) {
            this.length = length;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class IntegerValidator implements Validator<String> {

        private final IsInteger isInteger;

        public IntegerValidator(IsInteger integer) {
            this.isInteger = integer;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FloatValidator implements Validator<String> {

        private final IsFloat isFloat;

        public FloatValidator(IsFloat aFloat) {
            this.isFloat = aFloat;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DateValidator implements Validator<String> {

        private final IsDate isDate;

        public DateValidator(IsDate aDate) {
            this.isDate = aDate;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class UUIDValidator implements Validator<String> {

        private final IsUUID isUUID;

        public UUIDValidator(IsUUID isUUID) {
            this.isUUID = isUUID;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class MatchesValidator implements Validator<String> {

        private final Matches matches;

        private final Pattern pattern;

        public MatchesValidator(Matches matches) {
            this.matches = matches;
            this.pattern = Pattern.compile(matches.regexp());
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NumberValidator implements Validator<Number> {

        private final NumberValue number;

        public NumberValidator(NumberValue number) {
            this.number = number;
        }

        @Override
        public void validate(Number value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Number> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class EnumValidator implements Validator<String> {

        private final IsEnum isEnum;

        public EnumValidator(IsEnum anEnum) {
            this.isEnum = anEnum;
        }

        @Override
        public void validate(String value, String field, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getValidatedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
