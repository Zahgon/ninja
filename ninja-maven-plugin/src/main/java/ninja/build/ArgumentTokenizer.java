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
package ninja.build;

import java.util.List;
import java.util.LinkedList;

/**
 * Utility class which can tokenize a String into a list of String arguments,
 * with behavior similar to parsing command line arguments to a program.
 * Quoted Strings are treated as single arguments, and escaped characters
 * are translated so that the tokenized arguments have the same meaning.
 * Since all methods are static, the class is declared abstract to prevent
 * instantiation.
 * @version $Id$
 */
public abstract class ArgumentTokenizer {

    private static final int NO_TOKEN_STATE = 0;

    private static final int NORMAL_TOKEN_STATE = 1;

    private static final int SINGLE_QUOTE_STATE = 2;

    private static final int DOUBLE_QUOTE_STATE = 3;

    public static List<String> tokenize(String arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> tokenize(String arguments, boolean stringify) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String _escapeQuotesAndBackslashes(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
