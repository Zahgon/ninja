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

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;

/**
 * Parameter in a Route.
 *
 * @author Joe Lauer
 */
public class RouteParameter {

    // eg. {id: [0-9]+}
    // index of where token starts
    private final int index;

    // "{id: [0-9]+}"
    private final String token;

    // "id"
    private final String name;

    // "[0-9]+"
    private final String regex;

    public RouteParameter(int index, String token, String name, String regex) {
        this.index = index;
        this.token = token;
        this.name = name;
        this.regex = regex;
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public Map<String, RouteParameter> parse(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
