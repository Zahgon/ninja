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

import com.google.common.base.Preconditions;

/**
 * An HTTP cookie
 *
 * @author James Roper
 */
public class Cookie {

    private final String name;

    private final String value;

    private final String comment;

    private final String domain;

    private final int maxAge;

    private final String path;

    private final boolean secure;

    private final boolean httpOnly;

    public Cookie(String name, String value, String comment, String domain, int maxAge, String path, boolean secure, boolean httpOnly) {
        this.name = name;
        this.value = value;
        this.comment = comment;
        this.domain = domain;
        this.maxAge = maxAge;
        this.path = path;
        this.secure = secure;
        this.httpOnly = httpOnly;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxAge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSecure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHttpOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(Cookie like) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final String name;

        private String value;

        private String comment;

        private String domain;

        private int maxAge = -1;

        private String path = "/";

        private boolean secure;

        private boolean httpOnly;

        private Builder(String name, String value) {
            this.name = name;
            this.value = value;
        }

        private Builder(Cookie like) {
            name = like.name;
            value = like.value;
            comment = like.comment;
            domain = like.domain;
            maxAge = like.maxAge;
            path = like.path;
            secure = like.secure;
            httpOnly = like.httpOnly;
        }

        public Cookie build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setValue(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setComment(String comment) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setDomain(String domain) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setMaxAge(int maxAge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setPath(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSecure(boolean secure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setHttpOnly(boolean httpOnly) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
