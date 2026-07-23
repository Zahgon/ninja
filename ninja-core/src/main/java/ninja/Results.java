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

import java.util.Optional;
import ninja.utils.NoHttpBody;

/**
 * Convenience methods for the generation of Results.
 *
 * {@link Results#forbidden() generates a results and sets it to forbidden.
 *
 * A range of shortcuts are available from here.
 *
 * @author rbauer
 */
public class Results {

    public static Result status(int statusCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result ok() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result created(Optional<String> url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result notFound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result forbidden() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result unauthorized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result badRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result noContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result internalServerError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result redirect(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result redirectTemporary(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result contentType(String contentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result html() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result text() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result json() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result jsonp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result xml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result TODO() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Result webSocketContinue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AsyncResult async() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
