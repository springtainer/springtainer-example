package com.avides.springboot.springtainer.example.contextleak;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * First of three scenarios proving that a bounded {@code spring.test.context.cache.maxSize} (see pom.xml's failsafe
 * {@code systemPropertyVariables}) makes Spring evict - and therefore cleanly close - a no-longer-current test
 * context as soon as a differently-configured one needs the single cache slot, which in turn stops this container
 * via the existing {@code ContextClosedEvent} listener. No container is ever shared between two distinct contexts:
 * each gets its own, freshly-started, empty one.
 * <p>
 * Must run first - see the explicit alphabetical failsafe {@code runOrder} in pom.xml.
 */
@SpringBootTest(classes = MinimalMysqlAndMockserverConfig.class, properties = "context-leak.scenario=A")
class ContextLeakScenario1AIT
{
    @Test
    void capturesTheContainerCreatedForThisConfiguration()
    {
        var mysqlIds = RunningContainers.idsForService("mysql");

        assertThat(mysqlIds).as("exactly one mysql container for this configuration").hasSize(1);

        SharedTestState.scenario1MysqlContainerId = mysqlIds.get(0);
    }
}
