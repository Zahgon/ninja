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

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zeroturnaround.exec.ProcessExecutor;
import org.zeroturnaround.exec.ProcessResult;
import org.zeroturnaround.exec.StartedProcess;
import org.zeroturnaround.exec.listener.ProcessListener;

public class RunClassInSeparateJvmMachine {

    static private final Logger log = LoggerFactory.getLogger(RunClassInSeparateJvmMachine.class);

    private final String name;

    private OutputStream output;

    StartedProcess activeProcess;

    private final AtomicBoolean restarting;

    // Main class that will be used to load...
    private final String classNameWithMainToRun;

    private final String classpath;

    private final List<String> jvmArguments;

    // basedir of project this plugin run in
    private final File mavenBaseDir;

    public RunClassInSeparateJvmMachine(String name, String classNameWithMainToRun, List<String> classpath, List<String> jvmArguments, File mavenBaseDir) {
        this(name, classNameWithMainToRun, StringUtils.join(classpath, File.pathSeparator), jvmArguments, mavenBaseDir);
    }

    public RunClassInSeparateJvmMachine(String name, String classNameWithMainToRun, String classpath, List<String> jvmArguments, File mavenBaseDir) {
        this.name = name;
        this.output = System.out;
        this.classNameWithMainToRun = classNameWithMainToRun;
        this.classpath = classpath;
        this.jvmArguments = jvmArguments;
        this.mavenBaseDir = mavenBaseDir;
        this.restarting = new AtomicBoolean(false);
    }

    public OutputStream getOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOutput(OutputStream output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StartedProcess getActiveProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActiveProcess(StartedProcess activeProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void restart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    StartedProcess startProcess() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ProcessExecutor buildProcessExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
