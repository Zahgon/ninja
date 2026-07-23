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
package ninja.params;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ninja.Context;
import ninja.session.FlashScope;
import ninja.session.Session;
import ninja.uploads.FileItem;
import ninja.validation.Validation;
import com.google.common.collect.ImmutableMap;
import com.google.inject.Inject;
import ninja.websockets.WebSocketHandshake;
import ninja.websockets.WebSocketHandshakeExtractor;

/**
 * Built in argument extractors
 *
 * @author James Roper
 */
public class ArgumentExtractors {

    private static final Map<Class<?>, ArgumentExtractor<?>> STATIC_EXTRACTORS = ImmutableMap.<Class<?>, ArgumentExtractor<?>>builder().put(Context.class, new ContextExtractor()).put(Validation.class, new ValidationExtractor()).put(Session.class, new SessionExtractor()).put(FlashScope.class, new FlashExtractor()).put(WebSocketHandshake.class, new WebSocketHandshakeExtractor()).build();

    public static ArgumentExtractor<?> getExtractorForType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ContextExtractor implements ArgumentExtractor<Context> {

        @Override
        public Context extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Context> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ValidationExtractor implements ArgumentExtractor<Validation> {

        @Override
        public Validation extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Validation> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SessionExtractor implements ArgumentExtractor<Session> {

        @Override
        public Session extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<Session> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FlashExtractor implements ArgumentExtractor<FlashScope> {

        @Override
        public FlashScope extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<FlashScope> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class PathParamExtractor implements ArgumentExtractor<String> {

        private final String key;

        public PathParamExtractor(PathParam pathParam) {
            this.key = pathParam.value();
        }

        @Override
        public String extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ParamExtractor implements ArgumentExtractor<String> {

        private final String key;

        public ParamExtractor(Param param) {
            this.key = param.value();
        }

        @Override
        public String extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ParamsExtractor implements ArgumentExtractor<String[]> {

        private final String key;

        public ParamsExtractor(Params param) {
            this.key = param.value();
        }

        @Override
        public String[] extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String[]> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FileItemParamExtractor implements ArgumentExtractor<FileItem> {

        private final String key;

        public FileItemParamExtractor(Param param) {
            this.key = param.value();
        }

        @Override
        public FileItem extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<FileItem> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FileItemParamsExtractor implements ArgumentExtractor<FileItem[]> {

        private final String key;

        public FileItemParamsExtractor(Params param) {
            this.key = param.value();
        }

        @Override
        public FileItem[] extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<FileItem[]> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FileParamExtractor implements ArgumentExtractor<File> {

        private final String key;

        public FileParamExtractor(Param param) {
            this.key = param.value();
        }

        @Override
        public File extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<File> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FileParamsExtractor implements ArgumentExtractor<File[]> {

        private final String key;

        public FileParamsExtractor(Params param) {
            this.key = param.value();
        }

        @Override
        public File[] extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<File[]> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class InputStreamParamExtractor implements ArgumentExtractor<InputStream> {

        private final String key;

        public InputStreamParamExtractor(Param param) {
            this.key = param.value();
        }

        @Override
        public InputStream extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<InputStream> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class InputStreamParamsExtractor implements ArgumentExtractor<InputStream[]> {

        private final String key;

        public InputStreamParamsExtractor(Params param) {
            this.key = param.value();
        }

        @Override
        public InputStream[] extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<InputStream[]> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class HeaderExtractor implements ArgumentExtractor<String> {

        private final String key;

        public HeaderExtractor(Header header) {
            this.key = header.value();
        }

        @Override
        public String extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class HeadersExtractor implements ArgumentExtractor<String[]> {

        private final String key;

        public HeadersExtractor(Headers headers) {
            this.key = headers.value();
        }

        @Override
        public String[] extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String[]> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SessionParamExtractor implements ArgumentExtractor<String> {

        private final String key;

        public SessionParamExtractor(SessionParam sessionParam) {
            this.key = sessionParam.value();
        }

        @Override
        public String extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<String> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class AttributeExtractor implements ArgumentExtractor<Object> {

        private final String key;

        private final Class<?> attributeType;

        @Inject
        public AttributeExtractor(Attribute attribute, ArgumentClassHolder attributeType) {
            this.key = attribute.value();
            this.attributeType = attributeType.getArgumentClass();
        }

        @Override
        public Object extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings({ "rawtypes", "unchecked" })
        public Class getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class BodyAsExtractor<T> implements ArgumentExtractor<T> {

        private final Class<T> bodyType;

        public BodyAsExtractor(Class<T> bodyType) {
            this.bodyType = bodyType;
        }

        @Override
        public T extract(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<T> getExtractedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getFieldName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
