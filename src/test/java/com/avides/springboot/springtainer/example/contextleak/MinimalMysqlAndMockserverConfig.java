package com.avides.springboot.springtainer.example.contextleak;

import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.context.annotation.Configuration;

import com.avides.springboot.springtainer.mockserver.EmbeddedMockserverContainerAutoConfiguration;
import com.avides.springboot.springtainer.mysql.EmbeddedMysqlContainerAutoConfiguration;

/**
 * Deliberately narrow test configuration: only the mysql and mockserver embedded containers are wired up, none of
 * {@code SpringtainerExampleApplication}'s other beans/auto-configuration. Shared by all {@code ContextLeakScenario*IT}
 * classes - they stay identical here and only differ via {@code @SpringBootTest(properties = ...)}, which is enough
 * on its own to make Spring's test context cache treat each as a distinct, uncacheable configuration.
 */
@Configuration
@ImportAutoConfiguration({ EmbeddedMysqlContainerAutoConfiguration.class, EmbeddedMockserverContainerAutoConfiguration.class })
class MinimalMysqlAndMockserverConfig
{
    // nothing to do here
}
