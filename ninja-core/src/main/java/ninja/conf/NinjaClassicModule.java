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
package ninja.conf;

import ninja.cache.Cache;
import ninja.cache.CacheProvider;
import ninja.utils.ObjectMapperProvider;
import ninja.utils.XmlMapperProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.OptionalBinder;
import ninja.bodyparser.BodyParserEngineJson;
import ninja.bodyparser.BodyParserEngineMultipartPost;
import ninja.bodyparser.BodyParserEnginePost;
import ninja.bodyparser.BodyParserEngineXml;
import ninja.template.TemplateEngineFreemarker;
import ninja.template.TemplateEngineJson;
import ninja.template.TemplateEngineJsonP;
import ninja.template.TemplateEngineText;
import ninja.template.TemplateEngineXml;
import ninja.utils.NinjaProperties;
import ninja.scheduler.SchedulerSupport;

/**
 * The classic configuration of the ninja framework (jackson, freemarker,
 * postoffice, etc.)
 */
public class NinjaClassicModule extends AbstractModule {

    private final NinjaProperties ninjaProperties;

    private boolean freemarker;

    private boolean json;

    private boolean xml;

    private boolean cache;

    private boolean scheduler;

    public NinjaClassicModule(NinjaProperties ninjaProperties) {
        this(ninjaProperties, true);
    }

    public NinjaClassicModule(NinjaProperties ninjaProperties, boolean defaultEnabled) {
        this.ninjaProperties = ninjaProperties;
        this.freemarker = defaultEnabled;
        this.json = defaultEnabled;
        this.xml = defaultEnabled;
        this.cache = defaultEnabled;
        this.scheduler = defaultEnabled;
    }

    public NinjaClassicModule freemarker(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NinjaClassicModule json(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NinjaClassicModule xml(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NinjaClassicModule cache(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NinjaClassicModule scheduler(boolean scheduler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
