package com.avides.springboot.springtainer.example.contextleak;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * A genuinely different configuration from {@link ContextLeakScenario1AIT} - with {@code spring.test.context.cache.maxSize=1}
 * (see pom.xml), creating this context has no room left in the cache, so Spring evicts and closes scenario 1's context
 * *before* this class's tests run. That close must have already stopped scenario 1's container: this class only ever
 * sees its own, freshly-started one.
 */
@SpringBootTest(classes = MinimalMysqlAndMockserverConfig.class, properties = "context-leak.scenario=B")
class ContextLeakScenario2BIT
{
    @Test
    void scenario1sContainerWasStoppedByEvictionBeforeThisOneEvenStarted()
    {
        var mysqlIds = RunningContainers.idsForService("mysql");

        assertThat(mysqlIds)
                .as("scenario 1's container must be gone (evicted+closed), only this scenario's own fresh one should remain")
                .hasSize(1)
                .doesNotContain(SharedTestState.scenario1MysqlContainerId);

        SharedTestState.scenario2MysqlContainerId = mysqlIds.get(0);
    }
}
