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
package ninja.metrics.influxdb;

import java.util.concurrent.TimeUnit;
import metrics_influxdb.InfluxdbReporter;
import ninja.lifecycle.Dispose;
import ninja.lifecycle.Start;
import ninja.metrics.MetricsService;
import ninja.utils.NinjaProperties;
import ninja.utils.TimeUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.codahale.metrics.MetricFilter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import metrics_influxdb.InfluxdbHttp;

/**
 * Integration of Ninja Metrics with InfluxDB.
 *
 * @author James Moger
 */
@Singleton
public class NinjaInfluxDB {

    private final Logger log = LoggerFactory.getLogger(NinjaInfluxDB.class);

    private final NinjaProperties ninjaProperties;

    private final MetricsService metricsService;

    private InfluxdbReporter reporter;

    @Inject
    public NinjaInfluxDB(NinjaProperties ninjaProperties, MetricsService metricsService) {
        this.ninjaProperties = ninjaProperties;
        this.metricsService = metricsService;
    }

    @Start(order = 90)
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dispose(order = 10)
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
