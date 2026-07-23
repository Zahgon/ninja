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
package ninja.diagnostics;

import java.io.File;
import java.io.IOException;
import ninja.Result;

/**
 * Utility class for building <code>DiagnosticError</code> instances.
 *
 * @author Joe Lauer (https://twitter.com/jjlauer)
 * @author Fizzed, Inc. (http://fizzed.com)
 */
public class DiagnosticErrorBuilder {

    // base dir will remain static throughout life of app
    static String baseDirectory = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "java";

    static public DiagnosticError build404NotFoundDiagnosticError(boolean tryToReadLinesFromSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build404NotFoundDiagnosticError(Throwable cause, boolean tryToReadLinesFromSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build403ForbiddenDiagnosticError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build403ForbiddenDiagnosticError(Throwable cause, boolean tryToReadLinesFromSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build401UnauthorizedDiagnosticError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build500InternalServerErrorDiagnosticError(Throwable cause, boolean tryToReadLinesFromSourceCode, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError build400BadRequestDiagnosticError(Throwable cause, boolean tryToReadLinesFromSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError buildDiagnosticError(String title, Throwable throwable, boolean tryToReadLinesFromSourceCode, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError buildDiagnosticError(String title, Throwable throwable, String packageName, String fileName, int lineNumberOfError, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError buildDiagnosticError(String title, Throwable throwable, String relativeSourcePath, int lineNumberOfError, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public DiagnosticError buildDiagnosticError(String title, Throwable throwable, SourceSnippet snippet, int lineNumberOfError, Result underlyingResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public StackTraceElement findFirstStackTraceElementWithSourceCodeInProject(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public boolean sourceCodeExistsInProject(String sourceRelativePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public SourceSnippet tryToReadSourceSnippetInPackage(String packageName, String fileName, int lineFrom, int lineTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public SourceSnippet tryToReadSourceSnippet(String sourceRelativePath, int lineFrom, int lineTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static public String getSourceCodeRelativePathForStackTraceElement(StackTraceElement ste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
