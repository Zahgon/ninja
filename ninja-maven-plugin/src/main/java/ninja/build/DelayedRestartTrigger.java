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

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DelayedRestartTrigger extends Thread {

    static private final Logger log = LoggerFactory.getLogger(DelayedRestartTrigger.class);

    private boolean shutdown;

    private final AtomicInteger restartCount;

    private final AtomicInteger accumulatedTriggerCount;

    private final ReentrantLock restartLock;

    private final Condition restartRequested;

    private long settleDownMillis = 500;

    private final RunClassInSeparateJvmMachine runClassInSeparateJvmMachine;

    public DelayedRestartTrigger(RunClassInSeparateJvmMachine runClassInSeparateJvmMachine) {
        this.shutdown = false;
        this.setDaemon(true);
        this.setName("DelayedRestartTrigger");
        this.restartCount = new AtomicInteger(0);
        this.accumulatedTriggerCount = new AtomicInteger(0);
        this.restartLock = new ReentrantLock();
        this.restartRequested = this.restartLock.newCondition();
        this.runClassInSeparateJvmMachine = runClassInSeparateJvmMachine;
    }

    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRestartCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAccumulatedTriggerCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSettleDownMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSettleDownMillis(long settleDownMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
